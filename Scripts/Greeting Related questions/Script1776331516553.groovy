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

// ─────────────────────────────────────────────
// TEST CASE: Greeting Prompts Validation
// ─────────────────────────────────────────────

// STEP 1: Launch browser and login
WebUI.openBrowser('')
WebUI.navigateToUrl('https://ecovis.qa.yanipro.ai/login')

WebUI.setText(
	findTestObject('Object Repository/Page_Yani/input_Email Address_email'),
	'ayeshanizam39@gmail.com'
)
WebUI.setEncryptedText(
	findTestObject('Object Repository/Page_Yani/input_Password_password'),
	'B1ses7JdG2xGZvFq5DladQ=='
)
WebUI.click(findTestObject('Object Repository/Page_Yani/button_Sign In'))

// STEP 2: Navigate to BCM module
WebUI.click(findTestObject('Object Repository/Page_Yani/div_BCMBusiness Continuity Management'))

// ─────────────────────────────────────────────
// GREETING TEST 1: Simple Hello
// ─────────────────────────────────────────────
WebUI.setText(
	findTestObject('Object Repository/Page_Yani/textarea_All_prompt'),
	'Hello'
)
WebUI.click(findTestObject('Object Repository/Page_Yani/button_All_inline-flex items-center justify_48d61c'))

// ─────────────────────────────────────────────
// GREETING TEST 2: Hi
// ─────────────────────────────────────────────
WebUI.setText(
	findTestObject('Object Repository/Page_Yani/textarea_All_prompt'),
	'Hi'
)
WebUI.click(findTestObject('Object Repository/Page_Yani/button_All_inline-flex items-center justify_48d61c'))

// ─────────────────────────────────────────────
// GREETING TEST 3: Good Morning
// ─────────────────────────────────────────────
WebUI.setText(
	findTestObject('Object Repository/Page_Yani/textarea_All_prompt'),
	'Good Morning'
)
WebUI.click(findTestObject('Object Repository/Page_Yani/button_All_inline-flex items-center justify_48d61c'))

// ─────────────────────────────────────────────
// GREETING TEST 4: Good Evening
// ─────────────────────────────────────────────
WebUI.setText(
	findTestObject('Object Repository/Page_Yani/textarea_All_prompt'),
	'Good Evening'
)
WebUI.click(findTestObject('Object Repository/Page_Yani/button_All_inline-flex items-center justify_48d61c'))

// ─────────────────────────────────────────────
// GREETING TEST 5: How are you
// ─────────────────────────────────────────────
WebUI.setText(
	findTestObject('Object Repository/Page_Yani/textarea_All_prompt'),
	'How are you?'
)
WebUI.click(findTestObject('Object Repository/Page_Yani/button_All_inline-flex items-center justify_48d61c'))

// ─────────────────────────────────────────────
// GREETING TEST 6: Good Night
// ─────────────────────────────────────────────
WebUI.setText(
	findTestObject('Object Repository/Page_Yani/textarea_All_prompt'),
	'Good Night'
)
WebUI.click(findTestObject('Object Repository/Page_Yani/button_All_inline-flex items-center justify_48d61c'))

// ─────────────────────────────────────────────
// GREETING TEST 7: Goodbye
// ─────────────────────────────────────────────
WebUI.setText(
	findTestObject('Object Repository/Page_Yani/textarea_All_prompt'),
	'Goodbye'
)
WebUI.click(findTestObject('Object Repository/Page_Yani/button_All_inline-flex items-center justify_48d61c'))

// ─────────────────────────────────────────────
// STEP 3: Close browser
// ─────────────────────────────────────────────
WebUI.closeBrowser()