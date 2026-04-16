import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI


// Launch browser and login
WebUI.openBrowser('')
WebUI.navigateToUrl('https://ecovis.qa.yanipro.ai/login')
WebUI.setText(findTestObject('Object Repository/Page_Yani/input_Email Address_email'), 'ayeshanizam39@gmail.com')
WebUI.setEncryptedText(findTestObject('Object Repository/Page_Yani/input_Password_password'), 'B1ses7JdG2xGZvFq5DladQ==')
WebUI.click(findTestObject('Object Repository/Page_Yani/button_Sign In'))

// Navigate to BCM module
WebUI.click(findTestObject('Object Repository/Page_Yani/div_BCMBusiness Continuity Management'))

// Introductory Questions
WebUI.setText(findTestObject('Object Repository/Page_Yani/textarea_All_prompt'), 'Who are you?')
WebUI.click(findTestObject('Object Repository/Page_Yani/button_All_inline-flex items-center justify_48d61c'))

WebUI.setText(findTestObject('Object Repository/Page_Yani/textarea_All_prompt'), 'What is your name?')
WebUI.click(findTestObject('Object Repository/Page_Yani/button_All_inline-flex items-center justify_48d61c'))

WebUI.setText(findTestObject('Object Repository/Page_Yani/textarea_All_prompt'), 'What can you do?')
WebUI.click(findTestObject('Object Repository/Page_Yani/button_All_inline-flex items-center justify_48d61c'))

WebUI.setText(findTestObject('Object Repository/Page_Yani/textarea_All_prompt'), 'How can you help me?')
WebUI.click(findTestObject('Object Repository/Page_Yani/button_All_inline-flex items-center justify_48d61c'))

WebUI.setText(findTestObject('Object Repository/Page_Yani/textarea_All_prompt'), 'What are you?')
WebUI.click(findTestObject('Object Repository/Page_Yani/button_All_inline-flex items-center justify_48d61c'))

WebUI.setText(findTestObject('Object Repository/Page_Yani/textarea_All_prompt'), 'Tell me about yourself')
WebUI.click(findTestObject('Object Repository/Page_Yani/button_All_inline-flex items-center justify_48d61c'))

WebUI.setText(findTestObject('Object Repository/Page_Yani/textarea_All_prompt'), 'What is your purpose?')
WebUI.click(findTestObject('Object Repository/Page_Yani/button_All_inline-flex items-center justify_48d61c'))

WebUI.setText(findTestObject('Object Repository/Page_Yani/textarea_All_prompt'), 'Who created you?')
WebUI.click(findTestObject('Object Repository/Page_Yani/button_All_inline-flex items-center justify_48d61c'))

// Close browser
WebUI.closeBrowser()