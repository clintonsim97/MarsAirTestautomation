Feature: Test Search Flow of Mars UI


  Scenario: Check user able to make a successful search for flight with valid promo code
    Given Customer launch Mars Airlines UI page on chrome
    When Customer clicks on Departing Dropdown list and selects July
    And Customer clicks on Return  Dropdown list and selects December two years from now
    And Customer enters a valid code
    And Customer clicks on search
    Then Customer sees successful search for flights message
    
   Scenario: Check user able to see invalid code message
    Given Customer launch Mars Airlines UI page on chrome2
    When Customer clicks on Departing Dropdown list and selects July2
    And Customer clicks on Return  Dropdown list and selects December two years from now2
    And Customer enters a invalid code
    And Customer clicks on search2
    Then Customer sees invalid code message
    
   Scenario: Check user able to see no seat available messagee
    Given Customer launch Mars Airlines UI page on chrome3
    When Customer clicks on Departing Dropdown list and selects July3
    And Customer clicks on returning Dropdown list and selects July3 again
    And Customer clicks on search3
    Then Customer sees no seat available message
    



 





