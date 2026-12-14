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

WebUI.openBrowser(null)

WebUI.navigateToUrl(GlobalVariable.url)

WebUI.setText(findTestObject('UC2_repo/Page_Andima CRM/Page_Andima CRM/input_usernameandima.co.id'), GlobalVariable.email)

WebUI.setText(findTestObject('UC2_repo/Page_Andima CRM/Page_Andima CRM/input_'), GlobalVariable.password)

WebUI.sendKeys(findTestObject('UC2_repo/Page_Andima CRM/Page_Andima CRM/input__1'), Keys.chord(Keys.ENTER))

WebUI.click(findTestObject('UC5_repo/Page_Andima CRM/span_Monitoring Task of Field Agent'))

WebUI.waitForElementClickable(
	findTestObject('UC5_repo/Page_Andima CRM/td_PT Cipta Sarana Transindo'),
	10
)

WebUI.click(findTestObject('UC5_repo/Page_Andima CRM/td_PT Cipta Sarana Transindo'))

WebUI.click(findTestObject('UC5_repo/Page_Andima CRM/td_PT Cipta Sarana Transindo'))

WebUI.click(findTestObject('UC5_repo/Page_Andima CRM/button_See more'))

WebUI.click(findTestObject('UC5_repo/Page_Andima CRM/h2_Field Agent Worksheet'))

WebUI.click(findTestObject('UC5_repo/Page_Andima CRM/h3_ASSIGNMENT  CREATION INFORMATION'))

WebUI.click(findTestObject('UC5_repo/Page_Andima CRM/h3_ROUTE  HANDOVER TIME'))

WebUI.click(findTestObject('UC5_repo/Page_Andima CRM/h3_COMMODITY  CARGO DETAILS'))

WebUI.click(findTestObject('UC5_repo/Page_Andima CRM/h3_FIELD PHOTO EVIDENCE'))

WebUI.click(findTestObject('UC5_repo/Page_Andima CRM/h3_DOCUMENT ATTACHMENTS'))

WebUI.click(findTestObject('UC5_repo/Page_Andima CRM/span_VERIFICATION CHECKLIST  ISSUE STATUS'))

WebUI.click(findTestObject('UC5_repo/Page_Andima CRM/h3_FIELD ISSUES'))

WebUI.click(findTestObject('UC5_repo/Page_Andima CRM/button_Close'))

WebUI.click(findTestObject('UC5_repo/Page_Andima CRM/td_PT Cipta Sarana Transindo'))

WebUI.click(findTestObject('UC5_repo/Page_Andima CRM/td_Yohanes Catur Kurniawan'))

WebUI.waitForElementClickable(
	findTestObject('UC5_repo/Page_Andima CRM/td_PT Cipta Sarana Transindo'),
	10
)

WebUI.click(
	findTestObject('UC5_repo/Page_Andima CRM/td_PT Cipta Sarana Transindo')
)

