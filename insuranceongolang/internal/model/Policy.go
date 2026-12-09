
package model

import (
)

//==============================================================
// Policy Declaration
//==============================================================
type Policy struct {
    BaseModel
     PolicyNumber          PolicyNumber `gorm:"embedded;embeddedPrefix:policy_policyNumber"`
    EffectivePeriod          DateRange `gorm:"embedded;embeddedPrefix:policy_effectivePeriod"`
    TotalPremium          Money `gorm:"embedded;embeddedPrefix:policy_totalPremium"`
    InsurerId           *uint
    Insurer             *Insurer `gorm:"foreignKey:InsurerId"`
    CustomerId           *uint
    Customer             *Customer `gorm:"foreignKey:CustomerId"`
    ProductId           *uint
    Product             *InsuranceProduct `gorm:"foreignKey:ProductId"`
    AgentId           *uint
    Agent             *Agent `gorm:"foreignKey:AgentId"`
     Coverages             []PolicyCoverage `gorm:"foreignKey:CoveragesFromPolicyId"`
     InsuredObjects             []InsuredObject `gorm:"foreignKey:InsuredObjectsFromPolicyId"`
     Endorsements             []Endorsement `gorm:"foreignKey:EndorsementsFromPolicyId"`
    BillingAccountId           *uint
    BillingAccount             *BillingAccount `gorm:"foreignKey:BillingAccountId"`
     Beneficiaries             []Beneficiary `gorm:"foreignKey:BeneficiariesFromPolicyId"`
     Claims             []Claim `gorm:"foreignKey:ClaimsFromPolicyId"`
     ReinsuranceAgreements             []ReinsuranceAgreement `gorm:"foreignKey:ReinsuranceAgreementsFromPolicyId"`
    Status              PolicyStatus
    PaymentPlan              PaymentPlanType

// parent associations as their child
    PoliciesFromInsurerId    *uint
    PoliciesFromDistributorId    *uint
    PoliciesFromAgentId    *uint
    PoliciesFromCustomerId    *uint
    PoliciesFromBillingAccountId    *uint
    PoliciesFromReinsuranceAgreementId    *uint

}

