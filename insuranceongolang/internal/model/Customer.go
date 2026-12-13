
package model

import (
    "time"
)

//==============================================================
// Customer Declaration
//==============================================================
type Customer struct {
    BaseModel
     FirstName              string
    LastName              string
    OrganizationName              string
    TaxId              string
    DateOfBirth              time.Time
    PrimaryAddress          Address `gorm:"embedded;embeddedPrefix:customer_primaryAddress"`
     Applications             []Application `gorm:"foreignKey:ApplicationsFromCustomerId"`
     Policies             []Policy `gorm:"foreignKey:PoliciesFromCustomerId"`
     Claims             []Claim `gorm:"foreignKey:ClaimsFromCustomerId"`
     Agents             []Agent `gorm:"foreignKey:AgentsFromCustomerId"`
     Beneficiaries             []Beneficiary `gorm:"foreignKey:BeneficiariesFromCustomerId"`
    CustomerType              CustomerType

// parent associations as their child
    CustomersFromAgentId    *uint

}

