
package model

import (
)

//==============================================================
// ReinsuranceAgreement Declaration
//==============================================================
type ReinsuranceAgreement struct {
    BaseModel
     AgreementNumber              string
    EffectivePeriod          DateRange `gorm:"embedded;embeddedPrefix:reinsuranceAgreement_effectivePeriod"`
    Retention          Money `gorm:"embedded;embeddedPrefix:reinsuranceAgreement_retention"`
    Limit          Money `gorm:"embedded;embeddedPrefix:reinsuranceAgreement_limit"`
    CessionPercentage          Percentage `gorm:"embedded;embeddedPrefix:reinsuranceAgreement_cessionPercentage"`
    InsurerId           *uint
    Insurer             *Insurer `gorm:"foreignKey:InsurerId"`
     Policies             []Policy `gorm:"foreignKey:PoliciesFromReinsuranceAgreementId"`
    ReinsuranceType              ReinsuranceType
    TreatyType              TreatyType

// parent associations as their child
    ReinsuranceAgreementsFromInsurerId    *uint
    ReinsuranceAgreementsFromPolicyId    *uint

}

