
using System.ComponentModel.DataAnnotations;
using System.Collections.Generic;
using recruitmentBackend.Contracts;

namespace recruitmentBackend.Domain;

public class HiringManager : IValidatableObject
{
    public Guid Id { get; set; } = Guid.NewGuid();

    [Required]
    [Length(0, int.MaxValue)]
    public required virtual string FirstName { get; set; }
    [Required]
    [Length(0, int.MaxValue)]
    public required virtual string LastName { get; set; }
    [Required]
    [Length(0, int.MaxValue)]
    public required virtual string Title { get; set; }
    [Required]
    public required virtual EmailAddress Email { get; set; }
    [Required]
    public required virtual PhoneNumber Phone { get; set; }
    public virtual Organization? Organization { get; set; }
    public virtual Department? Department { get; set; }
    public virtual ICollection<JobRequisition> JobRequisitions { get; set; } = new List<JobRequisition>();

    public static HiringManager FromRequest(HiringManagerRequest request)
    {
        return new HiringManager
        {
            Id = request.Id,
            FirstName = request.FirstName,
            LastName = request.LastName,
            Title = request.Title,
            Email = request.Email,
            Phone = request.Phone,
        };
    }

    public IEnumerable<ValidationResult> Validate(
        ValidationContext validationContext)
    {
        // TODO: Add custom business validation rules here.

        yield break;
    }
}
