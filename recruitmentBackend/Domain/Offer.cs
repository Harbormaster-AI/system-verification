
using System.ComponentModel.DataAnnotations;
using System.Collections.Generic;
using recruitmentBackend.Contracts;

namespace recruitmentBackend.Domain;

public class Offer : IValidatableObject
{
    public Guid Id { get; set; } = Guid.NewGuid();

    [Required]
    [Length(0, int.MaxValue)]
    public required virtual string OfferNumber { get; set; }
    [Required]
    public required virtual Money BaseSalary { get; set; }
    [Required]
    public required virtual Percentage BonusTarget { get; set; }
    [Required]
    public required virtual Money EquityGrant { get; set; }
    [Required]
    public required virtual DateOnly StartDate { get; set; }
    [Required]
    public required virtual DateOnly ExpirationDate { get; set; }
    public virtual Application? Application { get; set; }
    public virtual ICollection<OfferApproval> Approvals { get; set; } = new List<OfferApproval>();
    public virtual OfferStatus? Status { get; set; }
    public virtual ContractType? ContractType { get; set; }

    public static Offer FromRequest(OfferRequest request)
    {
        return new Offer
        {
            Id = request.Id,
            OfferNumber = request.OfferNumber,
            BaseSalary = request.BaseSalary,
            BonusTarget = request.BonusTarget,
            EquityGrant = request.EquityGrant,
            StartDate = request.StartDate,
            ExpirationDate = request.ExpirationDate,
            Status = request.Status,
            ContractType = request.ContractType,
        };
    }

    public IEnumerable<ValidationResult> Validate(
        ValidationContext validationContext)
    {
        // TODO: Add custom business validation rules here.

        yield break;
    }
}
