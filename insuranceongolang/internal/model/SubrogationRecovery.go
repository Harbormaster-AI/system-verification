
package model

import (
    "time"
)

//==============================================================
// SubrogationRecovery Declaration
//==============================================================
type SubrogationRecovery struct {
    BaseModel
     RecoveryReference              string
    Amount          Money `gorm:"embedded;embeddedPrefix:subrogationRecovery_amount"`
    RecoveryDate              time.Time
    ClaimId           *uint
    Claim             *Claim `gorm:"foreignKey:ClaimId"`
    ExposureId           *uint
    Exposure             *Exposure `gorm:"foreignKey:ExposureId"`
    CounterpartyId           *uint
    Counterparty             *ThirdParty `gorm:"foreignKey:CounterpartyId"`
    Status              SubrogationStatus

// parent associations as their child
    SubrogationsFromClaimId    *uint
    SubrogationsFromThirdPartyId    *uint

}

