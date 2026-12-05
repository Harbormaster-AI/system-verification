
using System.ComponentModel.DataAnnotations;
using System.Collections.Generic;
using recruitmentBackend.Contracts;

namespace recruitmentBackend.Domain;

public class Skill : IValidatableObject
{
    public Guid Id { get; set; } = Guid.NewGuid();

    [Required]
    [Length(0, int.MaxValue)]
    public required virtual string Name { get; set; }
    public virtual ICollection<Resume> Resumes { get; set; } = new List<Resume>();
    public virtual SkillCategory? Category { get; set; }

    public static Skill FromRequest(SkillRequest request)
    {
        return new Skill
        {
            Id = request.Id,
            Name = request.Name,
            Category = request.Category,
        };
    }

    public IEnumerable<ValidationResult> Validate(
        ValidationContext validationContext)
    {
        // TODO: Add custom business validation rules here.

        yield break;
    }
}
