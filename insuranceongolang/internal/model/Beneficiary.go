
package model

import (
)

//==============================================================
// Beneficiary Declaration
//==============================================================
type Beneficiary struct {
    BaseModel
     Name              string
    Share          Percentage `gorm:"embedded;embeddedPrefix:beneficiary_share"`
    PolicyId           *uint
    Policy             *Policy `gorm:"foreignKey:PolicyId"`
    CustomerId           *uint
    Customer             *Customer `gorm:"foreignKey:CustomerId"`
    Relationship              RelationshipType

// parent associations as their child
    BeneficiariesFromCustomerId    *uint
    BeneficiariesFromPolicyId    *uint

}

