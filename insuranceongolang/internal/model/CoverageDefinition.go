
package model

import (
)

//==============================================================
// CoverageDefinition Declaration
//==============================================================
type CoverageDefinition struct {
    BaseModel
     Name              string
    DefaultLimit          Money `gorm:"embedded;embeddedPrefix:coverageDefinition_defaultLimit"`
    DefaultDeductible          Money `gorm:"embedded;embeddedPrefix:coverageDefinition_defaultDeductible"`
    AsMandatory              bool
    ProductId           *uint
    Product             *InsuranceProduct `gorm:"foreignKey:ProductId"`
    CoverageType              CoverageType

// parent associations as their child
    CoverageDefinitionsFromInsuranceProductId    *uint

}

