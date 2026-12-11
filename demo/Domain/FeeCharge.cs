
using System.ComponentModel.DataAnnotations;
using System.Collections.Generic;
using demo.Contracts;

namespace demo.Domain;

public class FeeCharge : IValidatableObject
{
    public Guid Id { get; set; } = Guid.NewGuid();

    [Required]
    [Length(0, int.MaxValue)]
    public required virtual long FeechargeId { get; set; }
    [Required]
    [Length(0, int.MaxValue)]
    public required virtual string FeeCode { get; set; }
    [Required]
    [Length(0, int.MaxValue)]
    public required virtual Money Amount { get; set; }
    [Required]
    [Length(0, int.MaxValue)]
    public required virtual DateOnly AppliedOn { get; set; }
    [Length(0, int.MaxValue)]
    public virtual Account? Account { get; set; }
    [Length(0, int.MaxValue)]
    public virtual LoanAccount? LoanAccount { get; set; }
    [Length(0, int.MaxValue)]
    public virtual FeeType? FeeType { get; set; }

    public static FeeCharge FromRequest(FeeChargeRequest request)
    {
        return new FeeCharge
        {
            Id = request.Id,
            FeeCode = request.FeeCode,
            Amount = request.Amount,
            AppliedOn = request.AppliedOn,
            FeeType = request.FeeType,
        };
    }

    public IEnumerable<ValidationResult> Validate(
        ValidationContext validationContext)
    {
        // TODO: Add custom business validation rules here.

        yield break;
    }
}
