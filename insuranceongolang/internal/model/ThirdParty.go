
package model

import (
)

//==============================================================
// ThirdParty Declaration
//==============================================================
type ThirdParty struct {
    BaseModel
     Name              string
    TaxId              string
    Address          Address `gorm:"embedded;embeddedPrefix:thirdParty_address"`
     Subrogations             []SubrogationRecovery `gorm:"foreignKey:SubrogationsFromThirdPartyId"`
    PartyType              ThirdPartyType

// parent associations as their child

}

