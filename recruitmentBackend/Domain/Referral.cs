
using System.ComponentModel.DataAnnotations;
using System.Collections.Generic;
using recruitmentBackend.Contracts;

namespace recruitmentBackend.Domain;

public class Referral : IValidatableObject
{
    public Guid Id { get; set; } = Guid.NewGuid();

    [Required]
    [Length(0, int.MaxValue)]
    public required virtual string ReferralCode { get; set; }
    [Required]
    [Length(0, int.MaxValue)]
    public required virtual string Relationship { get; set; }
    [Required]
    public required virtual bool BonusEligible { get; set; }
    public virtual Candidate? Candidate { get; set; }
    public virtual Employee? ReferrerEmployee { get; set; }
    public virtual AgencyRecruiter? ReferrerAgencyRecruiter { get; set; }

    public static Referral FromRequest(ReferralRequest request)
    {
        return new Referral
        {
            Id = request.Id,
            ReferralCode = request.ReferralCode,
            Relationship = request.Relationship,
            BonusEligible = request.BonusEligible,
        };
    }

    public IEnumerable<ValidationResult> Validate(
        ValidationContext validationContext)
    {
        // TODO: Add custom business validation rules here.

        yield break;
    }
}
