using recruitmentBackend.Domain;
using recruitmentBackend.Contracts;

namespace recruitmentBackend.Persistence;

public interface IDepartmentRepository
{
    Task<Department?> GetByIdAsync(Guid id, CancellationToken cancellationToken);
    Task<IReadOnlyList<Department>> GetAllAsync(CancellationToken cancellationToken);
    Task AddAsync(Department department, CancellationToken cancellationToken);
    Task UpdateAsync(Department department, CancellationToken cancellationToken);
    Task DeleteAsync(Department department, CancellationToken cancellationToken);

    Task AddToHiringManagersAsync( MultipleAssociationRequest request, CancellationToken cancellationToken);
    Task RemoveFromHiringManagersAsync( MultipleAssociationRequest request, CancellationToken cancellationToken);
    Task AddToRecruitersAsync( MultipleAssociationRequest request, CancellationToken cancellationToken);
    Task RemoveFromRecruitersAsync( MultipleAssociationRequest request, CancellationToken cancellationToken);
    Task AddToEmployeesAsync( MultipleAssociationRequest request, CancellationToken cancellationToken);
    Task RemoveFromEmployeesAsync( MultipleAssociationRequest request, CancellationToken cancellationToken);
    Task AddToJobRequisitionsAsync( MultipleAssociationRequest request, CancellationToken cancellationToken);
    Task RemoveFromJobRequisitionsAsync( MultipleAssociationRequest request, CancellationToken cancellationToken);

}
