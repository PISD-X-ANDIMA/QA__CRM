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

WebUI.waitForElementClickable(new TestObject('tombolWeek').addProperty('xpath', ConditionType.EQUALS, "//button[normalize-space()='Week']"), 10)
WebUI.click(new TestObject('tombolWeek').addProperty('xpath', ConditionType.EQUALS, "//button[normalize-space()='Week']"))
WebUI.delay(1)

WebUI.waitForElementClickable(new TestObject('tombolNextRange').addProperty('xpath', ConditionType.EQUALS, "//button[@aria-label='Next range' or @title='Next range'] | //button[normalize-space()='Today']/following-sibling::button[2] | //button[normalize-space()='Today']/following-sibling::button[1]"), 10)
WebUI.enhancedClick(new TestObject('tombolNextRange').addProperty('xpath', ConditionType.EQUALS, "//button[@aria-label='Next range' or @title='Next range'] | //button[normalize-space()='Today']/following-sibling::button[2] | //button[normalize-space()='Today']/following-sibling::button[1]"))
WebUI.delay(1)

WebUI.waitForElementClickable(new TestObject('kotakTanggal').addProperty('xpath', ConditionType.EQUALS, "(//div[contains(normalize-space(.), '14 Dec')] | //*[normalize-space(text())='14 Dec']/parent::*)[last()]"), 10)
WebUI.enhancedClick(new TestObject('kotakTanggal').addProperty('xpath', ConditionType.EQUALS, "(//div[contains(normalize-space(.), '14 Dec')] | //*[normalize-space(text())='14 Dec']/parent::*)[last()]"))
WebUI.delay(1)

WebUI.waitForElementClickable(new TestObject('tombolCreateMeeting').addProperty('xpath', ConditionType.EQUALS, "(//*[self::button or self::span][contains(normalize-space(.), 'Create Meeting')])[1]"), 10)
WebUI.enhancedClick(new TestObject('tombolCreateMeeting').addProperty('xpath', ConditionType.EQUALS, "(//*[self::button or self::span][contains(normalize-space(.), 'Create Meeting')])[1]"))

WebUI.waitForElementVisible(new TestObject('dropdownCompany').addProperty('xpath', ConditionType.EQUALS, "//select[.//option[contains(normalize-space(.), 'Select Company')]] | (//select)[1]"), 15)
WebUI.selectOptionByValue(new TestObject('dropdownCompany').addProperty('xpath', ConditionType.EQUALS, "//select[.//option[contains(normalize-space(.), 'Select Company')]] | (//select)[1]"), '8b585094-7364-4951-a98f-1f088e9377bf', false)

WebUI.waitForElementVisible(new TestObject('kolomAgenda').addProperty('xpath', ConditionType.EQUALS, "//input[contains(@placeholder, 'Enter agenda')]"), 10)
WebUI.setText(new TestObject('kolomAgenda').addProperty('xpath', ConditionType.EQUALS, "//input[contains(@placeholder, 'Enter agenda')]"), 'Meeting 2')

WebUI.waitForElementVisible(new TestObject('kolomLokasi').addProperty('xpath', ConditionType.EQUALS, "//input[contains(@placeholder, 'Enter location')]"), 10)
WebUI.setText(new TestObject('kolomLokasi').addProperty('xpath', ConditionType.EQUALS, "//input[contains(@placeholder, 'Enter location')]"), 'Kampus')

WebUI.scrollToElement(new TestObject('radioWeekly').addProperty('xpath', ConditionType.EQUALS, "//label[contains(normalize-space(.), 'Weekly')]//input | //*[contains(normalize-space(text()), 'Weekly')]/preceding-sibling::input[1] | //input[@type='radio'][2]"), 5)
WebUI.enhancedClick(new TestObject('radioWeekly').addProperty('xpath', ConditionType.EQUALS, "//label[contains(normalize-space(.), 'Weekly')]//input | //*[contains(normalize-space(text()), 'Weekly')]/preceding-sibling::input[1] | //input[@type='radio'][2]"))

WebUI.scrollToElement(new TestObject('tombolSave').addProperty('xpath', ConditionType.EQUALS, "//button[normalize-space()='Save']"), 5)
WebUI.waitForElementClickable(new TestObject('tombolSave').addProperty('xpath', ConditionType.EQUALS, "//button[normalize-space()='Save']"), 10)
WebUI.enhancedClick(new TestObject('tombolSave').addProperty('xpath', ConditionType.EQUALS, "//button[normalize-space()='Save']"))
WebUI.delay(2)

WebUI.waitForElementClickable(new TestObject('tombolNextRange').addProperty('xpath', ConditionType.EQUALS, "//button[@aria-label='Next range' or @title='Next range'] | //button[normalize-space()='Today']/following-sibling::button[2] | //button[normalize-space()='Today']/following-sibling::button[1]"), 10)
WebUI.enhancedClick(new TestObject('tombolNextRange').addProperty('xpath', ConditionType.EQUALS, "//button[@aria-label='Next range' or @title='Next range'] | //button[normalize-space()='Today']/following-sibling::button[2] | //button[normalize-space()='Today']/following-sibling::button[1]"))
WebUI.delay(2)

WebUI.closeBrowser()