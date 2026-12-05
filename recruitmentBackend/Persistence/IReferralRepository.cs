using recruitmentBackend.Domain;
using recruitmentBackend.Contracts;

namespace recruitmentBackend.Persistence;

public interface IReferralRepository
{
    Task<Referral?> GetByIdAsync(Guid id, CancellationToken cancellationToken);
    Task<IReadOnlyList<Referral>> GetAllAsync(CancellationToken cancellationToken);
    Task AddAsync(Referral referral, CancellationToken cancellationToken);
    Task UpdateAsync(Referral referral, CancellationToken cancellationToken);
    Task DeleteAsync(Referral referral, CancellationToken cancellationToken);


}
