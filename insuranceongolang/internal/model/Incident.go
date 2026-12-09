
package model

import (
)

//==============================================================
// Incident Declaration
//==============================================================
type Incident struct {
    BaseModel
     Location          Address `gorm:"embedded;embeddedPrefix:incident_location"`
    Description              string
    ClaimId           *uint
    Claim             *Claim `gorm:"foreignKey:ClaimId"`
     InsuredObjects             []InsuredObject `gorm:"foreignKey:InsuredObjectsFromIncidentId"`
    IncidentType              PerilType

// parent associations as their child

}

