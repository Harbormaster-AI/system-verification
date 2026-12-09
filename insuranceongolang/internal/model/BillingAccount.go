
package model

import (
)

//==============================================================
// BillingAccount Declaration
//==============================================================
type BillingAccount struct {
    BaseModel
     AccountNumber              string
    Balance          Money `gorm:"embedded;embeddedPrefix:billingAccount_balance"`
    CustomerId           *uint
    Customer             *Customer `gorm:"foreignKey:CustomerId"`
     Policies             []Policy `gorm:"foreignKey:PoliciesFromBillingAccountId"`
     Invoices             []Invoice `gorm:"foreignKey:InvoicesFromBillingAccountId"`
     Payments             []Payment `gorm:"foreignKey:PaymentsFromBillingAccountId"`
    Status              BillingStatus

// parent associations as their child

}

