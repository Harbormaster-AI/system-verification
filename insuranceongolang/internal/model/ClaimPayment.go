
package model

import (
    "time"
)

//==============================================================
// ClaimPayment Declaration
//==============================================================
type ClaimPayment struct {
    BaseModel
     PaymentNumber              string
    Amount          Money `gorm:"embedded;embeddedPrefix:claimPayment_amount"`
    PaymentDate              time.Time
    ClaimId           *uint
    Claim             *Claim `gorm:"foreignKey:ClaimId"`
    ExposureId           *uint
    Exposure             *Exposure `gorm:"foreignKey:ExposureId"`
    BeneficiaryId           *uint
    Beneficiary             *Beneficiary `gorm:"foreignKey:BeneficiaryId"`
    ServiceProvisionerId           *uint
    ServiceProvisioner             *ServiceProvisioner `gorm:"foreignKey:ServiceProvisionerId"`
    CustomerId           *uint
    Customer             *Customer `gorm:"foreignKey:CustomerId"`
    PayeeType              PayeeType
    Method              PaymentMethod
    Status              PaymentStatus

// parent associations as their child
    ClaimPaymentsFromClaimId    *uint
    PaymentsFromExposureId    *uint

}

