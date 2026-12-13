
package model

import (
    "time"
)

//==============================================================
// Quote Declaration
//==============================================================
type Quote struct {
    BaseModel
     QuoteNumber              string
    TotalPremium          Money `gorm:"embedded;embeddedPrefix:quote_totalPremium"`
    RatingDate              time.Time
    AsBound              bool
    ApplicationId           *uint
    Application             *Application `gorm:"foreignKey:ApplicationId"`
     UnderwritingDecisions             []UnderwritingDecision `gorm:"foreignKey:UnderwritingDecisionsFromQuoteId"`
    PolicyId           *uint
    Policy             *Policy `gorm:"foreignKey:PolicyId"`

// parent associations as their child
    QuotesFromApplicationId    *uint

}

