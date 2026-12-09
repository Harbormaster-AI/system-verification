
package model

import (
    "time"
)

//==============================================================
// Payment Declaration
//==============================================================
type Payment struct {
    BaseModel
     PaymentReference              string
    Amount          Money `gorm:"embedded;embeddedPrefix:payment_amount"`
    PaymentDate              time.Time
    InvoiceId           *uint
    Invoice             *Invoice `gorm:"foreignKey:InvoiceId"`
    BillingAccountId           *uint
    BillingAccount             *BillingAccount `gorm:"foreignKey:BillingAccountId"`
    PolicyId           *uint
    Policy             *Policy `gorm:"foreignKey:PolicyId"`
    Method              PaymentMethod
    Status              PaymentStatus

// parent associations as their child
    PaymentsFromBillingAccountId    *uint
    PaymentsFromInvoiceId    *uint

}

