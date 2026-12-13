
package model

import (
)

//==============================================================
// InsuranceProduct Declaration
//==============================================================
type InsuranceProduct struct {
    BaseModel
     Name              string
    ProductCode              string
    InsurerId           *uint
    Insurer             *Insurer `gorm:"foreignKey:InsurerId"`
     CoverageDefinitions             []CoverageDefinition `gorm:"foreignKey:CoverageDefinitionsFromInsuranceProductId"`
    LineOfBusiness              LineOfBusiness

// parent associations as their child
    ProductsFromInsurerId    *uint

}

