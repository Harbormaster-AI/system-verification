
package model

import (
)

//==============================================================
// Exposure Declaration
//==============================================================
type Exposure struct {
    BaseModel
     ClaimId           *uint
    Claim             *Claim `gorm:"foreignKey:ClaimId"`
    PolicyCoverageId           *uint
    PolicyCoverage             *PolicyCoverage `gorm:"foreignKey:PolicyCoverageId"`
    InsuredObjectId           *uint
    InsuredObject             *InsuredObject `gorm:"foreignKey:InsuredObjectId"`
     Reserves             []ClaimReserve `gorm:"foreignKey:ReservesFromExposureId"`
     Payments             []ClaimPayment `gorm:"foreignKey:PaymentsFromExposureId"`
    ExposureType              ExposureType
    Status              ExposureStatus

// parent associations as their child
    ExposuresFromClaimId    *uint

}

