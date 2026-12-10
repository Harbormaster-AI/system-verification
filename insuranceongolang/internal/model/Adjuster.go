
package model

import (
)

//==============================================================
// Adjuster Declaration
//==============================================================
type Adjuster struct {
    BaseModel
     FirstName              string
    LastName              string
    LicenseNumber              string
     Claims             []Claim `gorm:"foreignKey:ClaimsFromAdjusterId"`
     ServiceProviders             []ServiceProvisioner `gorm:"foreignKey:ServiceProvidersFromAdjusterId"`
    AdjusterType              AdjusterType

// parent associations as their child

}

