
using System.ComponentModel.DataAnnotations;
using System.Collections.Generic;
using recruitmentBackend.Contracts;

namespace recruitmentBackend.Domain;

public class OfferApproval : IValidatableObject
{
    public Guid Id { get; set; } = Guid.NewGuid();

    [Required]
    public required virtual DateOnly DecidedAt { get; set; }
    public virtual Offer? Offer { get; set; }
    public virtual Employee? Approver { get; set; }
    public virtual ApprovalStatus? Status { get; set; }

    public static OfferApproval FromRequest(OfferApprovalRequest request)
    {
        return new OfferApproval
        {
            Id = request.Id,
            DecidedAt = request.DecidedAt,
            Status = request.Status,
        };
    }

    public IEnumerable<ValidationResult> Validate(
        ValidationContext validationContext)
    {
        // TODO: Add custom business validation rules here.

        yield break;
    }
}
