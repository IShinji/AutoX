/**
 * Too Good To Go (TGTG) Auto.js 抢单脚本 (自动刷新版)
 *
 * 【重要环境准备】
 * 1. 需要在安卓手机安装 Auto.js/AutoX.js。
 * 2. 必须在系统设置中为 Auto.js 开启【无障碍服务】(Accessibility)。
 * 3. 必须在系统设置中为 Auto.js 开启【悬浮窗权限】(用于显示日志和停止按钮)。
 * 4. 请提前在 TGTG 中配置好【免密支付】。
 *
 * 【脚本逻辑概述】
 * 解决 TGTG 页面不自动刷新的问题：
 * 1. 脚本在“列表页”寻找目标商家并点击进入详情页。
 * 2. 在“详情页”寻找“预订”按钮。如果找到则点击并跳转去付款。
 * 3. 如果在“详情页”没有找到预订按钮（比如售罄状态），则模拟返回键退回列表页。
 * 4. 循环此过程，实现不断刷新库存状态的目的。
 */

// ================== 配置区域 ==================

// 目标商家的名称关键字（在列表页能唯一对应你要抢的那家店的文字就行）
// 例如："Starbucks", "面包店", 或者是具体的地点名
const TARGET_STORE_NAME = "填写你的目标商家名称";

// 适配你手机上 TGTG App 的语言，填写“预订”按钮可能出现的文字
const KEYWORDS_RESERVE = ["Reserve", "Reserve now", "预订", "預訂"];

// 适配付款页面的按钮文字
const KEYWORDS_PAY = ["Pay", "Confirm", "确认", "確認", "Pay with Google Pay"];

// 寻找按钮时的检测间隔 (毫秒)
const LOOP_INTERVAL_MS = 800;

// 页面加载的等待时间 (毫秒)，返回列表或进入详情时需要给App一点时间加载数据
const PAGE_LOAD_DELAY = 1500;

// 抢购成功或达到尝试次数后退出脚本
const MAX_ATTEMPTS = 5;

// ==============================================

console.show();
log("TGTG 自动刷新抢单脚本已启动...");
log("请确保已经停留在目标店家的列表页面，并且能看到目标商家！");

let hasReserved = false;
let payAttempts = 0;

while (true) {
    if (!hasReserved) {
        log("----------------------------------------");

        // 步骤 1: 尝试在当前页面寻找预订按钮 (假设我们在详情页)
        let reserveBtnFound = false;
        for (let i = 0; i < KEYWORDS_RESERVE.length; i++) {
            let keyword = KEYWORDS_RESERVE[i];
            let targetBtn = textStartsWith(keyword).findOnce() || descStartsWith(keyword).findOnce();

            if (targetBtn) {
                log("❗ 发现预订按钮: [" + keyword + "]");
                let bounds = targetBtn.bounds();
                if (bounds && bounds.centerX() > 0 && bounds.centerY() > 0) {
                    log("⚡ 执行点击预订...");
                    click(bounds.centerX(), bounds.centerY());
                    reserveBtnFound = true;
                    hasReserved = true;
                    log("✅ 预订按钮已点击，等待进入付款页面...");
                    sleep(2500); // 留出时间给付款页面加载
                    break;
                }
            }
        }

        // 步骤 2: 如果找不到预订按钮，说明可能还没放货或者我们在列表页
        if (!reserveBtnFound) {
            // 检查当前是不是在列表页（屏幕上有目标商家的名字）
            let storeItem = textContains(TARGET_STORE_NAME).findOnce() || descContains(TARGET_STORE_NAME).findOnce();

            if (storeItem) {
                // 如果在列表页看到了商家，说明我们需要点进去看详情并刷新
                log("👀 发现目标商家: [" + TARGET_STORE_NAME + "]，点击进入详情页...");
                let bounds = storeItem.bounds();
                if (bounds && bounds.centerX() > 0 && bounds.centerY() > 0) {
                    click(bounds.centerX(), bounds.centerY());
                    // 等待详情页加载
                    sleep(PAGE_LOAD_DELAY);
                } else {
                    log("⚠️ 找到商家但坐标无效，尝试使用普通点击");
                    storeItem.click();
                    sleep(PAGE_LOAD_DELAY);
                }
            } else {
                // 既没有预订按钮，也没有商家名字。
                // 这通常意味着我们在详情页（但是名字不是配置的关键词），我们需要退出来刷新。
                log("🔙 未发现预订按钮，也未在列表找到商家，执行返回刷新...");
                back(); // 模拟物理返回键回列表
                sleep(PAGE_LOAD_DELAY); // 给列表页加载刷新的时间
            }
        }

    } else {
        // 步骤 3: 付款流程
        log("💸 正在寻找确认付款按钮...");

        let payBtnFound = false;
        for (let i = 0; i < KEYWORDS_PAY.length; i++) {
            let keyword = KEYWORDS_PAY[i];
            let targetBtn = textContains(keyword).findOnce() || descContains(keyword).findOnce();

            if (targetBtn) {
                log("❗ 发现付款按钮: [" + keyword + "]");
                let bounds = targetBtn.bounds();
                if (bounds && bounds.centerX() > 0 && bounds.centerY() > 0) {
                    click(bounds.centerX(), bounds.centerY());
                    sleep(200);
                    click(bounds.centerX(), bounds.centerY()); // 双击防手抖/未生效

                    payBtnFound = true;
                    log("🎉 款项确认已执行！请核对是否购买成功！");
                    sleep(5000);
                    exit();
                }
            }
        }

        if (!payBtnFound) {
            payAttempts++;
            log("⏳ 尚未找到付款按钮，重试... (" + payAttempts + "/" + MAX_ATTEMPTS + ")");
            if (payAttempts >= MAX_ATTEMPTS) {
                log("❌ 多次尝试未找到付款按钮，可能有网络延迟或被弹回，重置状态。");
                hasReserved = false;
                payAttempts = 0;
            }
        }
    }

    sleep(LOOP_INTERVAL_MS);
}
