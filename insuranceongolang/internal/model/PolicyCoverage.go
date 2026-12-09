
package model

import (
)

//==============================================================
// PolicyCoverage Declaration
//==============================================================
type PolicyCoverage struct {
    BaseModel
     Limit          Money `gorm:"embedded;embeddedPrefix:policyCoverage_limit"`
    Deductible          Money `gorm:"embedded;embeddedPrefix:policyCoverage_deductible"`
    Premium          Money `gorm:"embedded;embeddedPrefix:policyCoverage_premium"`
    PolicyId           *uint
    Policy             *Policy `gorm:"foreignKey:PolicyId"`
     InsuredObjects             []InsuredObject `gorm:"foreignKey:InsuredObjectsFromPolicyCoverageId"`
    CoverageType              CoverageType

// parent associations as their child
    CoveragesFromPolicyId    *uint
    CoveragesFromInsuredObjectId    *uint

}

