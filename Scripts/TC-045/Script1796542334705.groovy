import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable as GlobalVariable

WebUI.openBrowser('')
WebUI.maximizeWindow()
WebUI.navigateToUrl(GlobalVariable.Link_Andima)

WebUI.waitForElementVisible(new TestObject('kolomEmail').addProperty('xpath', ConditionType.EQUALS, "//input[@type='email' or @type='text']"), 10)
WebUI.setText(new TestObject('kolomEmail').addProperty('xpath', ConditionType.EQUALS, "//input[@type='email' or @type='text']"), GlobalVariable.Email_Kentson)
WebUI.setText(new TestObject('kolomPassword').addProperty('xpath', ConditionType.EQUALS, "//input[@type='password']"), GlobalVariable.Password_Kentson)
WebUI.click(new TestObject('tombolLogin').addProperty('xpath', ConditionType.EQUALS, "//button[normalize-space()='LOGIN' or normalize-space()='Login']"))

WebUI.waitForElementClickable(new TestObject('menuMeetingSchedule').addProperty('xpath', ConditionType.EQUALS, "//*[self::a or self::span][contains(normalize-space(.), 'Meeting Schedule')]"), 15)
WebUI.click(new TestObject('menuMeetingSchedule').addProperty('xpath', ConditionType.EQUALS, "//*[self::a or self::span][contains(normalize-space(.), 'Meeting Schedule')]"))

WebUI.waitForElementClickable(new TestObject('dropdownFilterSales').addProperty('xpath', ConditionType.EQUALS, "//button[@id='manager-sales-exec-filter' or contains(., 'Sales Executive') or contains(., 'All Sales')]"), 15)
WebUI.enhancedClick(new TestObject('dropdownFilterSales').addProperty('xpath', ConditionType.EQUALS, "//button[@id='manager-sales-exec-filter' or contains(., 'Sales Executive') or contains(., 'All Sales')]"))
WebUI.delay(1)

WebUI.waitForElementClickable(new TestObject('opsiSales').addProperty('xpath', ConditionType.EQUALS, "//*[normalize-space(text())='Samuel Mulyadinata']"), 10)
WebUI.enhancedClick(new TestObject('opsiSales').addProperty('xpath', ConditionType.EQUALS, "//*[normalize-space(text())='Samuel Mulyadinata']"))
WebUI.delay(1)

WebUI.waitForElementClickable(new TestObject('kartuMeetingSales').addProperty('xpath', ConditionType.EQUALS, "(//div[contains(normalize-space(.), 'Meeting 1') and contains(normalize-space(.), '08:00')])[last()]"), 15)
WebUI.scrollToElement(new TestObject('kartuMeetingSales').addProperty('xpath', ConditionType.EQUALS, "(//div[contains(normalize-space(.), 'Meeting 1') and contains(normalize-space(.), '08:00')])[last()]"), 5)
WebUI.enhancedClick(new TestObject('kartuMeetingSales').addProperty('xpath', ConditionType.EQUALS, "(//div[contains(normalize-space(.), 'Meeting 1') and contains(normalize-space(.), '08:00')])[last()]"))
WebUI.delay(2)

WebUI.closeBrowser()