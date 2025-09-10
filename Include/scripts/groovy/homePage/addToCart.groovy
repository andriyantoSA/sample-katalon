package homePage
import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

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

import internal.GlobalVariable

import org.openqa.selenium.WebElement
import org.openqa.selenium.WebDriver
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



class addToCart {
	/**
	 * The step definitions below match with Katalon sample Gherkin steps
	 */
	@Given("User add item to Cart")
	def addProducts(io.cucumber.datatable.DataTable dataTable) {
		// Mengambil list produk dari table
	    List<Map<String, String>> products = dataTable.asMaps(String.class, String.class)

	    for (Map<String, String> productRow : products) {
	        String productName = productRow.get("productName")
	        // Buat TestObject dinamis berdasarkan nama produk
	        TestObject btnAddToCart = new TestObject().addProperty(
	            "xpath", 
	            ConditionType.EQUALS, 
	            "//div[text()='" + productName + "']/ancestor::div[@class='inventory_item']//button[contains(@id,'add-to-cart')]"
	        )
	        WebUI.click(btnAddToCart)
	        WebUI.comment("Produk ditambahkan ke keranjang: " + productName)
	    }
	}

	@When("User click cart")
	def clickCartIcon() {
		TestObject btnCart = new TestObject().addProperty("xpath", ConditionType.EQUALS, "//*[@id='shopping_cart_container']/a")
		
		WebUI.click(btnCart)
	}
	
	@Then("User success add item to cart")
	def verifySuccessAddToCart() {
		TestObject btnCheckout = new TestObject().addProperty(
			"id",
			ConditionType.EQUALS,
			"checkout"
		)
		
		boolean isHeaderPresent = WebUI.verifyElementPresent(btnCheckout, 5, FailureHandling.OPTIONAL)

		WebUI.comment(isHeaderPresent 
		    ? "Berhasil menambahkan kedalam keranjang: Berhasil." 
		    : "Gagal menambahkan kedalam keranjang: Gagal")
		
		if (!isHeaderPresent) {
		    WebUI.verifyElementPresent(btnCheckout, 5)
		}
	}
}