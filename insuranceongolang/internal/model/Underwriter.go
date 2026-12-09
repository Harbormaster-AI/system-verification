
package model

import (
)

//==============================================================
// Underwriter Declaration
//==============================================================
type Underwriter struct {
    BaseModel
     FirstName              string
    LastName              string
    EmployeeId              string
    AuthorityLimit          Money `gorm:"embedded;embeddedPrefix:underwriter_authorityLimit"`
     Decisions             []UnderwritingDecision `gorm:"foreignKey:DecisionsFromUnderwriterId"`
    InsurerId           *uint
    Insurer             *Insurer `gorm:"foreignKey:InsurerId"`

// parent associations as their child

}

