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

WebUI.navigateToUrl(url)

WebUI.setText(findTestObject('UC5_repo/UC6_repo/Page_Andima CRM/input_usernameandima.co.id'), email)

WebUI.setText(findTestObject('UC5_repo/UC6_repo/Page_Andima CRM/input_'), password)

WebUI.sendKeys(findTestObject('UC5_repo/UC6_repo/Page_Andima CRM/input__1'), Keys.chord(Keys.ENTER))

WebUI.click(findTestObject('UC5_repo/UC6_repo/Page_Andima CRM/span_Manage Field Agent Accounts'))

WebUI.click(findTestObject('UC5_repo/UC6_repo/Page_Andima CRM/td_COM-FA-005'))

WebUI.click(findTestObject('UC5_repo/UC6_repo/Page_Andima CRM/td_Aurelia Vodenza'))

WebUI.click(findTestObject('UC5_repo/UC6_repo/Page_Andima CRM/td_aurelandima.co.id'))

WebUI.click(findTestObject('UC5_repo/UC6_repo/Page_Andima CRM/td_Field Agent'))

WebUI.click(findTestObject('UC5_repo/UC6_repo/Page_Andima CRM/svg_lucide lucide-square-pen lucide-pen-box luci'))

