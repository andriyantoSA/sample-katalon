Feature: Login Success

  Scenario: Berhasil Login Menggunakan Valid Username dan Password
    Given User Open Web URL
    When User Input Username and Password
    And User Click Login
    Then User Success Login
