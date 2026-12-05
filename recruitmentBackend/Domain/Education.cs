
using System.ComponentModel.DataAnnotations;
using System.Collections.Generic;
using recruitmentBackend.Contracts;

namespace recruitmentBackend.Domain;

public class Education : IValidatableObject
{
    public Guid Id { get; set; } = Guid.NewGuid();

    [Required]
    [Length(0, int.MaxValue)]
    public required virtual string SchoolName { get; set; }
    [Required]
    [Length(0, int.MaxValue)]
    public required virtual string FieldOfStudy { get; set; }
    [Required]
    public required virtual DateOnly GraduationDate { get; set; }
    public virtual Resume? Resume { get; set; }
    public virtual DegreeType? Degree { get; set; }

    public static Education FromRequest(EducationRequest request)
    {
        return new Education
        {
            Id = request.Id,
            SchoolName = request.SchoolName,
            FieldOfStudy = request.FieldOfStudy,
            GraduationDate = request.GraduationDate,
            Degree = request.Degree,
        };
    }

    public IEnumerable<ValidationResult> Validate(
        ValidationContext validationContext)
    {
        // TODO: Add custom business validation rules here.

        yield break;
    }
}
