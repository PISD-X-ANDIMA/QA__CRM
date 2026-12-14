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

WebUI.setText(findTestObject('Page_Andima CRM/Record Conversation/Page_Andima CRM/input_usernameandima.co.id'), GlobalVariable.emailLogin)

WebUI.setText(findTestObject('Page_Andima CRM/Record Conversation/Page_Andima CRM/input_'), GlobalVariable.pwlogin)

WebUI.sendKeys(findTestObject('Page_Andima CRM/Record Conversation/Page_Andima CRM/input__1'), Keys.chord(Keys.ENTER))

WebUI.click(findTestObject('Page_Andima CRM/Record Conversation/Page_Andima CRM/span_Record Conversation'))

WebUI.click(findTestObject('Page_Andima CRM/Record Conversation/Page_Andima CRM/span_Record Conversation_1'))

WebUI.delay(3)

WebUI.waitForElementPresent(findTestObject('Page_Andima CRM/Record Conversation/Page_Andima CRM/input_Pick date from calendar'), 
    10)

WebUI.click(findTestObject('Page_Andima CRM/Record Conversation/Page_Andima CRM/span_WhatsApp (.txt)'))

WebUI.setText(findTestObject('Page_Andima CRM/Record Conversation/Page_Andima CRM/textarea_Discussion with Mr. Hendra (DSV) regard'), 
    GlobalVariable.textsumvalid)

WebUI.uploadFile(findTestObject('Page_Andima CRM/Record Conversation/Page_Andima CRM/input_hidden'), 'C:\\Users\\Lenovo\\Downloads\\conversation_1mb.txt')

WebUI.delay(10)

WebUI.click(findTestObject('Page_Andima CRM/Record Conversation/Page_Andima CRM/span_No'))

WebUI.click(findTestObject('Page_Andima CRM/Record Conversation/Page_Andima CRM/span_Save Record'))

WebUI.delay(3)

WebUI.verifyElementVisibleInViewport(findTestObject('Page_Andima CRM/Record Conversation/Page_Andima CRM/span_Record Conversation Saved'), 
    10)

