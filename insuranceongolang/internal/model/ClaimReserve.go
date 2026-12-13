
package model

import (
    "time"
)

//==============================================================
// ClaimReserve Declaration
//==============================================================
type ClaimReserve struct {
    BaseModel
     Amount          Money `gorm:"embedded;embeddedPrefix:claimReserve_amount"`
    SetDate              time.Time
    ClaimId           *uint
    Claim             *Claim `gorm:"foreignKey:ClaimId"`
    ExposureId           *uint
    Exposure             *Exposure `gorm:"foreignKey:ExposureId"`
    ReserveType              ReserveType
    Status              ReserveStatus

// parent associations as their child
    ReservesFromClaimId    *uint
    ReservesFromExposureId    *uint

}

