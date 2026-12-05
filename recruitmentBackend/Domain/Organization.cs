
using System.ComponentModel.DataAnnotations;
using System.Collections.Generic;
using recruitmentBackend.Contracts;

namespace recruitmentBackend.Domain;

public class Organization : IValidatableObject
{
    public Guid Id { get; set; } = Guid.NewGuid();

    [Required]
    [Length(0, int.MaxValue)]
    public required virtual string Name { get; set; }
    [Required]
    [Length(0, int.MaxValue)]
    public required virtual string LegalName { get; set; }
    [Required]
    public required virtual URL Website { get; set; }
    [Required]
    public required virtual Address Headquarters { get; set; }
    public virtual ICollection<Department> Departments { get; set; } = new List<Department>();
    public virtual ICollection<Recruiter> Recruiters { get; set; } = new List<Recruiter>();
    public virtual ICollection<HiringManager> HiringManagers { get; set; } = new List<HiringManager>();
    public virtual ICollection<SourcingChannel> SourcingChannels { get; set; } = new List<SourcingChannel>();
    public virtual ICollection<VendorAgreement> VendorAgreements { get; set; } = new List<VendorAgreement>();
    public virtual ICollection<JobRequisition> JobRequisitions { get; set; } = new List<JobRequisition>();

    public static Organization FromRequest(OrganizationRequest request)
    {
        return new Organization
        {
            Id = request.Id,
            Name = request.Name,
            LegalName = request.LegalName,
            Website = request.Website,
            Headquarters = request.Headquarters,
        };
    }

    public IEnumerable<ValidationResult> Validate(
        ValidationContext validationContext)
    {
        // TODO: Add custom business validation rules here.

        yield break;
    }
}
