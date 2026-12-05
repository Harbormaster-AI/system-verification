using recruitmentBackend.Domain;
using recruitmentBackend.Contracts;

namespace recruitmentBackend.Persistence;

public interface IRecruiterRepository
{
    Task<Recruiter?> GetByIdAsync(Guid id, CancellationToken cancellationToken);
    Task<IReadOnlyList<Recruiter>> GetAllAsync(CancellationToken cancellationToken);
    Task AddAsync(Recruiter recruiter, CancellationToken cancellationToken);
    Task UpdateAsync(Recruiter recruiter, CancellationToken cancellationToken);
    Task DeleteAsync(Recruiter recruiter, CancellationToken cancellationToken);

    Task AddToManagedRequisitionsAsync( MultipleAssociationRequest request, CancellationToken cancellationToken);
    Task RemoveFromManagedRequisitionsAsync( MultipleAssociationRequest request, CancellationToken cancellationToken);
    Task AddToOwnedApplicationsAsync( MultipleAssociationRequest request, CancellationToken cancellationToken);
    Task RemoveFromOwnedApplicationsAsync( MultipleAssociationRequest request, CancellationToken cancellationToken);
    Task AddToCommunicationsAsync( MultipleAssociationRequest request, CancellationToken cancellationToken);
    Task RemoveFromCommunicationsAsync( MultipleAssociationRequest request, CancellationToken cancellationToken);

}
