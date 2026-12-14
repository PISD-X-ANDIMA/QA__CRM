import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.llm.keyword.LlmKeywords as LLM
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testng.keyword.TestNGBuiltinKeywords as TestNGKW
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys
import org.openqa.selenium.WebElement as WebElement
import java.util.Arrays as Arrays

WebUI.openBrowser(null)

WebUI.navigateToUrl(GlobalVariable.url)

WebUI.setText(findTestObject('UC2_repo/Page_Andima CRM/input_usernameandima.co.id'), GlobalVariable.email)

WebUI.setText(findTestObject('UC2_repo/Page_Andima CRM/input_'), GlobalVariable.password)

WebUI.sendKeys(findTestObject('record/Page_Andima CRM/input__1'), Keys.chord(Keys.ENTER))

WebUI.click(findTestObject('record/Page_Andima CRM/span_Record Conversation'))

WebUI.click(findTestObject('record/Page_Andima CRM/button_Record Conversation'))

WebUI.click(findTestObject('record/Page_Andima CRM/h3_Record Conversation'))

WebUI.waitForElementClickable(findTestObject('record/Page_Andima CRM/button_Select Customer'), 10)

WebUI.click(findTestObject('record/Page_Andima CRM/button_Select Customer'))

WebUI.waitForElementClickable(findTestObject('record/Page_Andima CRM/button_PT Cipta Sarana Transindo (CUST-001)'), 10)

WebUI.click(findTestObject('record/Page_Andima CRM/button_PT Cipta Sarana Transindo (CUST-001)'))

TestObject dateObject = findTestObject('record/Page_Andima CRM/input_Pick date from calendar')

WebUI.executeJavaScript('\n    const dateInput = arguments[0];\n\n    const setter = Object.getOwnPropertyDescriptor(\n        HTMLInputElement.prototype,\n        \'value\'\n    ).set;\n\n    setter.call(dateInput, \'2026-12-03\');\n\n    dateInput.dispatchEvent(\n        new Event(\'input\', { bubbles: true })\n    );\n\n    dateInput.dispatchEvent(\n        new Event(\'change\', { bubbles: true })\n    );\n    ', 
    Arrays.asList(WebUI.findWebElement(dateObject, 10)))

WebUI.delay(1)

String tanggalAktual = WebUI.getAttribute(dateObject, 'value')

WebUI.comment('Tanggal aktual: ' + tanggalAktual)

WebUI.verifyMatch(tanggalAktual, '2026-12-03', false)

WebUI.setText(findTestObject('record/Page_Andima CRM/textarea_Discussion with Mr. Hendra (DSV) regard'), summary)

WebUI.waitForElementVisible(findTestObject('record/Page_Andima CRM/span_Maximum of 100 words reached. Cannot add mo'), 10)

WebUI.verifyElementVisible(findTestObject('record/Page_Andima CRM/span_Maximum of 100 words reached. Cannot add mo'))

WebUI.click(findTestObject('record/Page_Andima CRM/button_Cancel'))

