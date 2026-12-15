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

WebUI.waitForElementClickable(new TestObject('kartuMeetingEdit').addProperty('xpath', ConditionType.EQUALS, "(//div[contains(normalize-space(.), 'Meeting 1') and contains(normalize-space(.), '08:00')])[last()]"), 15)
WebUI.scrollToElement(new TestObject('kartuMeetingEdit').addProperty('xpath', ConditionType.EQUALS, "(//div[contains(normalize-space(.), 'Meeting 1') and contains(normalize-space(.), '08:00')])[last()]"), 5)
WebUI.enhancedClick(new TestObject('kartuMeetingEdit').addProperty('xpath', ConditionType.EQUALS, "(//div[contains(normalize-space(.), 'Meeting 1') and contains(normalize-space(.), '08:00')])[last()]"))
WebUI.delay(1)

WebUI.waitForElementClickable(new TestObject('tombolEdit').addProperty('xpath', ConditionType.EQUALS, "//button[normalize-space()='Edit']"), 10)
WebUI.enhancedClick(new TestObject('tombolEdit').addProperty('xpath', ConditionType.EQUALS, "//button[normalize-space()='Edit']"))
WebUI.delay(1)

WebUI.waitForElementClickable(new TestObject('radioOnlineLink').addProperty('xpath', ConditionType.EQUALS, "//label[contains(normalize-space(.), 'Online (Link)')]//input | //*[contains(normalize-space(text()), 'Online (Link)')]/preceding-sibling::input[1] | //*[contains(normalize-space(text()), 'Online (Link)')]"), 10)
WebUI.enhancedClick(new TestObject('radioOnlineLink').addProperty('xpath', ConditionType.EQUALS, "//label[contains(normalize-space(.), 'Online (Link)')]//input | //*[contains(normalize-space(text()), 'Online (Link)')]/preceding-sibling::input[1] | //*[contains(normalize-space(text()), 'Online (Link)')]"))
WebUI.delay(1)

WebUI.waitForElementVisible(new TestObject('kolomLinkMeeting').addProperty('xpath', ConditionType.EQUALS, "//input[contains(@placeholder, 'http') or contains(@placeholder, 'link') or contains(@placeholder, 'Link') or @type='url'] | //*[contains(normalize-space(text()), 'Online (Link)')]/following::input[1]"), 10)
WebUI.setText(new TestObject('kolomLinkMeeting').addProperty('xpath', ConditionType.EQUALS, "//input[contains(@placeholder, 'http') or contains(@placeholder, 'link') or contains(@placeholder, 'Link') or @type='url'] | //*[contains(normalize-space(text()), 'Online (Link)')]/following::input[1]"), 'https://kuliah.uajy.ac.id/')

WebUI.scrollToElement(new TestObject('tombolSave').addProperty('xpath', ConditionType.EQUALS, "//button[normalize-space()='Save']"), 5)
WebUI.waitForElementClickable(new TestObject('tombolSave').addProperty('xpath', ConditionType.EQUALS, "//button[normalize-space()='Save']"), 10)
WebUI.enhancedClick(new TestObject('tombolSave').addProperty('xpath', ConditionType.EQUALS, "//button[normalize-space()='Save']"))
WebUI.delay(2)

WebUI.closeBrowser()