
package model

import (
    "time"
)

//==============================================================
// UnderwritingDecision Declaration
//==============================================================
type UnderwritingDecision struct {
    BaseModel
     Notes              string
    DecisionDate              time.Time
    QuoteId           *uint
    Quote             *Quote `gorm:"foreignKey:QuoteId"`
    UnderwriterId           *uint
    Underwriter             *Underwriter `gorm:"foreignKey:UnderwriterId"`
    Decision              UnderwritingDecisionType

// parent associations as their child
    UnderwritingDecisionsFromQuoteId    *uint
    DecisionsFromUnderwriterId    *uint

}

