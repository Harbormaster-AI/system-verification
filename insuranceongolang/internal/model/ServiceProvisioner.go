
package model

import (
)

//==============================================================
// ServiceProvisioner Declaration
//==============================================================
type ServiceProvisioner struct {
    BaseModel
     Name              string
    TaxId              string
     Claims             []Claim `gorm:"foreignKey:ClaimsFromServiceProvisionerId"`
    ProviderType              ServiceProviderType
    NetworkStatus              NetworkStatus

// parent associations as their child
    ServiceProvidersFromClaimId    *uint
    ServiceProvidersFromAdjusterId    *uint

}

