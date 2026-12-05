
using System.ComponentModel.DataAnnotations;
using System.Collections.Generic;
using recruitmentBackend.Contracts;

namespace recruitmentBackend.Domain;

public class SourcingChannel : IValidatableObject
{
    public Guid Id { get; set; } = Guid.NewGuid();

    [Required]
    [Length(0, int.MaxValue)]
    public required virtual string Name { get; set; }
    public virtual Organization? Organization { get; set; }
    public virtual ICollection<JobPosting> JobPostings { get; set; } = new List<JobPosting>();
    public virtual ChannelType? ChannelType { get; set; }

    public static SourcingChannel FromRequest(SourcingChannelRequest request)
    {
        return new SourcingChannel
        {
            Id = request.Id,
            Name = request.Name,
            ChannelType = request.ChannelType,
        };
    }

    public IEnumerable<ValidationResult> Validate(
        ValidationContext validationContext)
    {
        // TODO: Add custom business validation rules here.

        yield break;
    }
}
