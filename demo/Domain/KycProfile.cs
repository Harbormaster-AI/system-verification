
using System.ComponentModel.DataAnnotations;
using System.Collections.Generic;
using demo.Contracts;

namespace demo.Domain;

public class KycProfile : IValidatableObject
{
    public Guid Id { get; set; } = Guid.NewGuid();

    [Required]
    [Length(0, int.MaxValue)]
    public required virtual long KycprofileId { get; set; }
    [Required]
    [Length(0, int.MaxValue)]
    public required virtual string ProfileId { get; set; }
    [Required]
    [Length(0, int.MaxValue)]
    public required virtual DateOnly LastReviewedOn { get; set; }
    [Length(0, int.MaxValue)]
    public virtual Customer? Customer { get; set; }
    [Length(0, int.MaxValue)]
    public virtual ICollection<IdentityDocument> IdentityDocuments { get; set; } = new List<IdentityDocument>();
    [Length(0, int.MaxValue)]
    public virtual ICollection<RiskAssessment> RiskAssessments { get; set; } = new List<RiskAssessment>();
    [Length(0, int.MaxValue)]
    public virtual ICollection<ScreeningResult> Screenings { get; set; } = new List<ScreeningResult>();
    [Length(0, int.MaxValue)]
    public virtual KycStatus? Status { get; set; }

    public static KycProfile FromRequest(KycProfileRequest request)
    {
        return new KycProfile
        {
            Id = request.Id,
            ProfileId = request.ProfileId,
            LastReviewedOn = request.LastReviewedOn,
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
