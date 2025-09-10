package login
import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.annotation.AfterTestCase
import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.checkpoint.Checkpoint
import com.kms.katalon.core.checkpoint.CheckpointFactory
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.testcase.TestCase
import com.kms.katalon.core.testcase.TestCaseFactory
import com.kms.katalon.core.testdata.TestData
import com.kms.katalon.core.testdata.TestDataFactory
import com.kms.katalon.core.testobject.ObjectRepository
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.webui.keyword.internal.WebUIAbstractKeyword

import internal.GlobalVariable

import org.openqa.selenium.WebElement
import org.openqa.selenium.WebDriver
import org.junit.After
import org.openqa.selenium.By

import com.kms.katalon.core.mobile.keyword.internal.MobileDriverFactory
import com.kms.katalon.core.webui.driver.DriverFactory

import com.kms.katalon.core.testobject.RequestObject
import com.kms.katalon.core.testobject.ResponseObject
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.testobject.TestObjectProperty

import com.kms.katalon.core.mobile.helper.MobileElementCommonHelper
import com.kms.katalon.core.util.KeywordUtil

import com.kms.katalon.core.webui.exception.WebElementNotFoundException

import cucumber.api.java.en.And
import cucumber.api.java.en.Given
import cucumber.api.java.en.Then
import cucumber.api.java.en.When



class loginSuccess {
	/**
	 * The step definitions below match with Katalon sample Gherkin steps
	 */
	@Given("User Open Web URL")
	def openBrowser() {
		WebUI.openBrowser('')
		WebUI.navigateToUrl(GlobalVariable.baseUrl)
		WebUI.maximizeWindow()
	}

	@When("User Input Username and Password")
	def inputUsernamePassword() {
		TestObject txUsername = new TestObject().addProperty("id", ConditionType.EQUALS, "user-name")
		TestObject txPassword = new TestObject().addProperty("id", ConditionType.EQUALS, "password")
		
		WebUI.setText(txUsername, "standard_user")
		WebUI.setText(txPassword, "secret_sauce")
	}
	
	@And("User Click Login")
	def clickBtnLogin() {
		TestObject btnLogin = new TestObject().addProperty("id", ConditionType.EQUALS, "login-button")
		
		WebUI.click(btnLogin)
	}

	@Then("User Success Login")
	def verifySuccessLogin() {
		// Buat TestObject menggunakan XPath sebagai indikator login berhasil
		TestObject lblHeader = new TestObject().addProperty(
			"xpath",
			ConditionType.EQUALS,
			"//*[@id='header_container']/div[2]/span"
		)
		
		boolean isHeaderPresent = WebUI.verifyElementPresent(lblHeader, 5, FailureHandling.OPTIONAL)

		WebUI.comment(isHeaderPresent 
		    ? "Login berhasil: Halaman utama muncul." 
		    : "Login gagal: Halaman utama tidak muncul.")
		
		if (!isHeaderPresent) {
		    // Assert agar test gagal jika login gagal
		    WebUI.verifyElementPresent(lblHeader, 5)
		}
	}
}