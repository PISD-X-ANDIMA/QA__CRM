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

WebUI.waitForElementClickable(new TestObject('tombolNextRange').addProperty('xpath', ConditionType.EQUALS, "//button[@aria-label='Next range' or @title='Next range'] | //button[.//*[contains(@class, 'chevron-right')]] | //button[normalize-space()='Today']/following-sibling::button[2]"), 10)
WebUI.enhancedClick(new TestObject('tombolNextRange').addProperty('xpath', ConditionType.EQUALS, "//button[@aria-label='Next range' or @title='Next range'] | //button[.//*[contains(@class, 'chevron-right')]] | //button[normalize-space()='Today']/following-sibling::button[2]"))
WebUI.delay(1)

WebUI.waitForElementClickable(new TestObject('kartuMeetingHapus').addProperty('xpath', ConditionType.EQUALS, "(//div[contains(normalize-space(.), 'Meeting 2') and not(.//div[contains(normalize-space(.), 'Meeting 2')])]/ancestor::div[contains(@class, 'cursor-pointer') or @role='button'][1] | //div[contains(normalize-space(.), 'Meeting 2') and not(.//div[contains(normalize-space(.), 'Meeting 2')])])[last()]"), 15)
WebUI.scrollToElement(new TestObject('kartuMeetingHapus').addProperty('xpath', ConditionType.EQUALS, "(//div[contains(normalize-space(.), 'Meeting 2') and not(.//div[contains(normalize-space(.), 'Meeting 2')])]/ancestor::div[contains(@class, 'cursor-pointer') or @role='button'][1] | //div[contains(normalize-space(.), 'Meeting 2') and not(.//div[contains(normalize-space(.), 'Meeting 2')])])[last()]"), 5)
WebUI.enhancedClick(new TestObject('kartuMeetingHapus').addProperty('xpath', ConditionType.EQUALS, "(//div[contains(normalize-space(.), 'Meeting 2') and not(.//div[contains(normalize-space(.), 'Meeting 2')])]/ancestor::div[contains(@class, 'cursor-pointer') or @role='button'][1] | //div[contains(normalize-space(.), 'Meeting 2') and not(.//div[contains(normalize-space(.), 'Meeting 2')])])[last()]"))
WebUI.delay(1)

WebUI.waitForElementClickable(new TestObject('tombolDelete').addProperty('xpath', ConditionType.EQUALS, "(//button[contains(normalize-space(.), 'Delete')])[1]"), 10)
WebUI.enhancedClick(new TestObject('tombolDelete').addProperty('xpath', ConditionType.EQUALS, "(//button[contains(normalize-space(.), 'Delete')])[1]"))
WebUI.delay(1)

WebUI.waitForElementClickable(new TestObject('tombolKonfirmasiDelete').addProperty('xpath', ConditionType.EQUALS, "(//button[contains(normalize-space(.), 'Delete')])[last()]"), 10)
WebUI.enhancedClick(new TestObject('tombolKonfirmasiDelete').addProperty('xpath', ConditionType.EQUALS, "(//button[contains(normalize-space(.), 'Delete')])[last()]"))
WebUI.delay(2)

WebUI.closeBrowser()