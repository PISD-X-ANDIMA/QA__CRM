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

WebUI.waitForElementClickable(new TestObject('modulCustomerSuccess').addProperty('xpath', ConditionType.EQUALS, "//a[contains(normalize-space(.), 'Open module') and contains(normalize-space(.), 'Customer Success')] | (//div[contains(normalize-space(.), 'Customer Success') and not(.//div[contains(normalize-space(.), 'Customer Success')])]/ancestor::div[contains(@class, 'cursor-pointer') or @role='button'][1] | //div[contains(normalize-space(.), 'Customer Success')])[last()]"), 15)
WebUI.enhancedClick(new TestObject('modulCustomerSuccess').addProperty('xpath', ConditionType.EQUALS, "//a[contains(normalize-space(.), 'Open module') and contains(normalize-space(.), 'Customer Success')] | (//div[contains(normalize-space(.), 'Customer Success') and not(.//div[contains(normalize-space(.), 'Customer Success')])]/ancestor::div[contains(@class, 'cursor-pointer') or @role='button'][1] | //div[contains(normalize-space(.), 'Customer Success')])[last()]"))

WebUI.waitForElementClickable(new TestObject('menuCustomerList').addProperty('xpath', ConditionType.EQUALS, "//*[self::a or self::span][contains(normalize-space(.), 'Customer List')]"), 15)
WebUI.click(new TestObject('menuCustomerList').addProperty('xpath', ConditionType.EQUALS, "//*[self::a or self::span][contains(normalize-space(.), 'Customer List')]"))
WebUI.delay(2)

WebUI.waitForElementClickable(new TestObject('dropdownFilterSales').addProperty('xpath', ConditionType.EQUALS, "//button[@id='manager-sales-exec-filter'] | //button[contains(normalize-space(.), 'Sales Executive') or contains(normalize-space(.), 'All Sales')]"), 15)
WebUI.click(new TestObject('dropdownFilterSales').addProperty('xpath', ConditionType.EQUALS, "//button[@id='manager-sales-exec-filter'] | //button[contains(normalize-space(.), 'Sales Executive') or contains(normalize-space(.), 'All Sales')]"))
WebUI.delay(1)

WebUI.waitForElementVisible(new TestObject('opsiSales').addProperty('xpath', ConditionType.EQUALS, "(//*[self::button or self::li or self::div or self::span][contains(normalize-space(.), 'Samuel Mulyadinata') and not(.//*[contains(normalize-space(.), 'Samuel Mulyadinata')])])[last()]"), 10)
WebUI.enhancedClick(new TestObject('opsiSales').addProperty('xpath', ConditionType.EQUALS, "(//*[self::button or self::li or self::div or self::span][contains(normalize-space(.), 'Samuel Mulyadinata') and not(.//*[contains(normalize-space(.), 'Samuel Mulyadinata')])])[last()]"))
WebUI.delay(1)

WebUI.waitForElementVisible(new TestObject('kolomSearch').addProperty('xpath', ConditionType.EQUALS, "//input[contains(@placeholder, 'Search Company')]"), 10)
WebUI.setText(new TestObject('kolomSearch').addProperty('xpath', ConditionType.EQUALS, "//input[contains(@placeholder, 'Search Company')]"), 'PT AYUTRANS UTAMA')
WebUI.delay(1)

WebUI.waitForElementClickable(new TestObject('tombolDetails').addProperty('xpath', ConditionType.EQUALS, "(//tr[contains(normalize-space(.), 'PT AYUTRANS UTAMA')]//*[self::button or self::a or self::span][contains(normalize-space(.), 'Details')] | //*[self::button or self::a or self::span][contains(normalize-space(.), 'Details')])[1]"), 15)
WebUI.scrollToElement(new TestObject('tombolDetails').addProperty('xpath', ConditionType.EQUALS, "(//tr[contains(normalize-space(.), 'PT AYUTRANS UTAMA')]//*[self::button or self::a or self::span][contains(normalize-space(.), 'Details')] | //*[self::button or self::a or self::span][contains(normalize-space(.), 'Details')])[1]"), 5)
WebUI.enhancedClick(new TestObject('tombolDetails').addProperty('xpath', ConditionType.EQUALS, "(//tr[contains(normalize-space(.), 'PT AYUTRANS UTAMA')]//*[self::button or self::a or self::span][contains(normalize-space(.), 'Details')] | //*[self::button or self::a or self::span][contains(normalize-space(.), 'Details')])[1]"))
WebUI.delay(2)

WebUI.closeBrowser()