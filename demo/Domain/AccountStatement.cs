
using System.ComponentModel.DataAnnotations;
using System.Collections.Generic;
using demo.Contracts;

namespace demo.Domain;

public class AccountStatement : IValidatableObject
{
    public Guid Id { get; set; } = Guid.NewGuid();

    [Required]
    [Length(0, int.MaxValue)]
    public required virtual long AccountstatementId { get; set; }
    [Required]
    [Length(0, int.MaxValue)]
    public required virtual string StatementNumber { get; set; }
    [Required]
    [Length(0, int.MaxValue)]
    public required virtual DateOnly PeriodStart { get; set; }
    [Required]
    [Length(0, int.MaxValue)]
    public required virtual DateOnly PeriodEnd { get; set; }
    [Required]
    [Length(0, int.MaxValue)]
    public required virtual Money OpeningBalance { get; set; }
    [Required]
    [Length(0, int.MaxValue)]
    public required virtual Money ClosingBalance { get; set; }
    [Length(0, int.MaxValue)]
    public virtual Account? Account { get; set; }
    [Length(0, int.MaxValue)]
    public virtual StatementDeliveryMethod? DeliveryMethod { get; set; }

    public static AccountStatement FromRequest(AccountStatementRequest request)
    {
        return new AccountStatement
        {
            Id = request.Id,
            StatementNumber = request.StatementNumber,
            PeriodStart = request.PeriodStart,
            PeriodEnd = request.PeriodEnd,
            OpeningBalance = request.OpeningBalance,
            ClosingBalance = request.ClosingBalance,
            DeliveryMethod = request.DeliveryMethod,
        };
    }

    public IEnumerable<ValidationResult> Validate(
        ValidationContext validationContext)
    {
        // TODO: Add custom business validation rules here.

        yield break;
    }
}
