
using System.ComponentModel.DataAnnotations;
using System.Collections.Generic;
using recruitmentBackend.Contracts;

namespace recruitmentBackend.Domain;

public class Resume : IValidatableObject
{
    public Guid Id { get; set; } = Guid.NewGuid();

    [Required]
    public required virtual URL FileUrl { get; set; }
    [Required]
    [Length(0, int.MaxValue)]
    public required virtual string Summary { get; set; }
    [Required]
    public required virtual DateOnly LastUpdated { get; set; }
    public virtual Candidate? Candidate { get; set; }
    public virtual ICollection<WorkExperience> Experiences { get; set; } = new List<WorkExperience>();
    public virtual ICollection<Education> Educations { get; set; } = new List<Education>();
    public virtual ICollection<Certification> Certifications { get; set; } = new List<Certification>();
    public virtual ICollection<Skill> Skills { get; set; } = new List<Skill>();

    public static Resume FromRequest(ResumeRequest request)
    {
        return new Resume
        {
            Id = request.Id,
            FileUrl = request.FileUrl,
            Summary = request.Summary,
            LastUpdated = request.LastUpdated,
        };
    }

    public IEnumerable<ValidationResult> Validate(
        ValidationContext validationContext)
    {
        // TODO: Add custom business validation rules here.

        yield break;
    }
}
