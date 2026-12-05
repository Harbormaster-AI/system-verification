using recruitmentBackend.Domain;
using recruitmentBackend.Contracts;

namespace recruitmentBackend.Persistence;

public interface IJobRequisitionRepository
{
    Task<JobRequisition?> GetByIdAsync(Guid id, CancellationToken cancellationToken);
    Task<IReadOnlyList<JobRequisition>> GetAllAsync(CancellationToken cancellationToken);
    Task AddAsync(JobRequisition jobRequisition, CancellationToken cancellationToken);
    Task UpdateAsync(JobRequisition jobRequisition, CancellationToken cancellationToken);
    Task DeleteAsync(JobRequisition jobRequisition, CancellationToken cancellationToken);

    Task AddToJobPostingsAsync( MultipleAssociationRequest request, CancellationToken cancellationToken);
    Task RemoveFromJobPostingsAsync( MultipleAssociationRequest request, CancellationToken cancellationToken);
    Task AddToApplicationsAsync( MultipleAssociationRequest request, CancellationToken cancellationToken);
    Task RemoveFromApplicationsAsync( MultipleAssociationRequest request, CancellationToken cancellationToken);

}
