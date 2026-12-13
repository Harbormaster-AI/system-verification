
package model

import (
    "time"
)

//==============================================================
// Endorsement Declaration
//==============================================================
type Endorsement struct {
    BaseModel
     EndorsementNumber              string
    EffectiveDate              time.Time
    Description              string
    PolicyId           *uint
    Policy             *Policy `gorm:"foreignKey:PolicyId"`

// parent associations as their child
    EndorsementsFromPolicyId    *uint

}

