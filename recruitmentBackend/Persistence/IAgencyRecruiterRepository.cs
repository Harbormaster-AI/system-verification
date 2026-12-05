using recruitmentBackend.Domain;
using recruitmentBackend.Contracts;

namespace recruitmentBackend.Persistence;

public interface IAgencyRecruiterRepository
{
    Task<AgencyRecruiter?> GetByIdAsync(Guid id, CancellationToken cancellationToken);
    Task<IReadOnlyList<AgencyRecruiter>> GetAllAsync(CancellationToken cancellationToken);
    Task AddAsync(AgencyRecruiter agencyRecruiter, CancellationToken cancellationToken);
    Task UpdateAsync(AgencyRecruiter agencyRecruiter, CancellationToken cancellationToken);
    Task DeleteAsync(AgencyRecruiter agencyRecruiter, CancellationToken cancellationToken);

    Task AddToSubmittedApplicationsAsync( MultipleAssociationRequest request, CancellationToken cancellationToken);
    Task RemoveFromSubmittedApplicationsAsync( MultipleAssociationRequest request, CancellationToken cancellationToken);
    Task AddToReferralsAsync( MultipleAssociationRequest request, CancellationToken cancellationToken);
    Task RemoveFromReferralsAsync( MultipleAssociationRequest request, CancellationToken cancellationToken);

}
