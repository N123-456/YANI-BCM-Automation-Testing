import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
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

WebUI.openBrowser('')

WebUI.navigateToUrl('https://ecovis.qa.yanipro.ai/login')

WebUI.setText(findTestObject('Object Repository/Page_Yani/input_Email Address_email'), 'ayeshanizam39@gmail.com')

WebUI.setEncryptedText(findTestObject('Object Repository/Page_Yani/input_Password_password'), 'B1ses7JdG2xGZvFq5DladQ==')

WebUI.click(findTestObject('Object Repository/Page_Yani/button_Password_peer h-4 w-4 shrink-0 borde_8d01d5'))

WebUI.click(findTestObject('Object Repository/Page_Yani/button_Sign In'))

WebUI.click(findTestObject('Object Repository/Page_Yani/div_BCMBusiness Continuity Management'))

WebUI.click(findTestObject('Object Repository/Page_Yani/img_All_w-7 h-7'))

WebUI.click(findTestObject('Object Repository/Page_Yani/svg_All_lucide lucide-chevron-up text-white'))

WebUI.click(findTestObject('Object Repository/Page_Yani/div_Sama'))

WebUI.click(findTestObject('Object Repository/Page_Yani/button_Upload'))

WebUI.click(findTestObject('Object Repository/Page_Yani/button_Load'))

WebUI.click(findTestObject('Object Repository/Page_Yani/button_Continue Indexing'))

WebUI.setText(findTestObject('Object Repository/Page_Yani/textarea_Sama_prompt'), 'maturity assessment of sama ')

WebUI.click(findTestObject('Object Repository/Page_Yani/button_Sama_inline-flex items-center justif_8dce3e'))

