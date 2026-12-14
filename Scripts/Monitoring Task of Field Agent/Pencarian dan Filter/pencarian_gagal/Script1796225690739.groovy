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

WebUI.click(findTestObject('UC2_repo/Page_Andima CRM/div_Good Evening,Please sign in with your regist'))

WebUI.setText(findTestObject('UC2_repo/Page_Andima CRM/input_usernameandima.co.id'), GlobalVariable.email)

WebUI.setText(findTestObject('UC2_repo/Page_Andima CRM/input__1'), GlobalVariable.password)

WebUI.sendKeys(findTestObject('UC2_repo/Page_Andima CRM/input__1'), Keys.chord(Keys.ENTER))

WebUI.click(findTestObject('UC2_repo/Page_Andima CRM/span_Monitoring Task of Field Agent'))


WebUI.setText(
    findTestObject('UC2_repo/Page_Andima CRM/input_Company Name or Field Agent'),
    'seto'
)

WebUI.waitForElementVisible(
    findTestObject('UC2_repo/Page_Andima CRM/h3_No Monitoring Tasks Found'),
    10
)

WebUI.verifyElementPresent(
    findTestObject('UC2_repo/Page_Andima CRM/h3_No Monitoring Tasks Found'),
    10
)