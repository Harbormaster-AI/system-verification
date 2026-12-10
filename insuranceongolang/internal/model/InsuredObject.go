
package model

import (
)

//==============================================================
// InsuredObject Declaration
//==============================================================
type InsuredObject struct {
    BaseModel
     Description              string
    SerialOrId              string
    PrimaryAddress          Address `gorm:"embedded;embeddedPrefix:insuredObject_primaryAddress"`
    PolicyId           *uint
    Policy             *Policy `gorm:"foreignKey:PolicyId"`
     Coverages             []PolicyCoverage `gorm:"foreignKey:CoveragesFromInsuredObjectId"`
    ObjectType              InsuredObjectType

// parent associations as their child
    InsuredObjectsFromPolicyId    *uint
    InsuredObjectsFromPolicyCoverageId    *uint
    InsuredObjectsFromIncidentId    *uint

}

