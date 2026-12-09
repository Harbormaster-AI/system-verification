
package model

import (
)

//==============================================================
// Distributor Declaration
//==============================================================
type Distributor struct {
    BaseModel
     Name              string
    LicenseNumber              string
    Region              string
     Insurers             []Insurer `gorm:"foreignKey:InsurersFromDistributorId"`
     Agents             []Agent `gorm:"foreignKey:AgentsFromDistributorId"`
     Policies             []Policy `gorm:"foreignKey:PoliciesFromDistributorId"`
    DistributorType              DistributionChannelType

// parent associations as their child
    DistributionPartnersFromInsurerId    *uint

}

